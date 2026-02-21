package com.omrbranch.baseclass;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * =============================================================== Project : OMR
 * Branch API Automation Framework Purpose : Enterprise BaseClass with
 * Environment support (dev/qa/uat/prod)
 *
 * Features: - Loads Config.properties once (static initialization) - Picks
 * RestAssured.baseURI based on 'env' key - Provides reusable request
 * initialization, headers, payload, request execution, response utilities, and
 * logging.
 *
 * Author : Velmurugan
 * ===============================================================
 */
public class BaseClass {
	

  /** Logger for framework-level logs */
  private static final Logger logger = LogManager.getLogger(BaseClass.class);

  /** Properties loaded from Config.properties (loaded once) */
  private static final Properties properties = new Properties();

  /** Default environment if env key is missing */
  private static final String DEFAULT_ENV = "qa";

  /** Default Base URI if env-based base uri is missing */
  private static final String DEFAULT_BASE_URI = "https://www.omrbranch.com";

  /** Rest-Assured request object */
  protected RequestSpecification reqSpec;

  /** Rest-Assured response object */
  protected Response response;

  // ===========================================================
  // STATIC INIT (RUNS ONCE)
  // ===========================================================
  static {
    try {
      loadConfigOnce();
    } catch (Exception e) {
      logger.error("Config load failed during static init", e);
    }

    try {
      initBaseUriByEnv();
    } catch (Exception e) {
      logger.error("BaseURI init failed during static init", e);
      RestAssured.baseURI = DEFAULT_BASE_URI; // fallback
    }
  }
  
  /**
   * Adds Preemptive Basic Authentication to the current request specification.
   * <p>
   * This method ensures that the {@code RequestSpecification} is initialized
   * before applying authentication. Preemptive basic authentication sends the
   * credentials in the first HTTP request itself, avoiding an extra 401
   * challenge-response cycle.
   * </p>
   *
   * @param userName the username required for Basic Authentication
   * @param password the password required for Basic Authentication
   *
   * @return the updated {@link io.restassured.specification.RequestSpecification}
   *         with Basic Authentication applied, allowing fluent method chaining
   */
  public RequestSpecification addBasicAuth(String userName, String password) {
    ensureRequestInitialized();

    if (userName == null || userName.trim().isEmpty()) {
      throw new IllegalArgumentException(
          "userName cannot be null/empty. Check Config.properties key: userName." + getEnv()
          + " | Also verify Config file path is correct and loaded.");
    }
    if (password == null || password.trim().isEmpty()) {
      throw new IllegalArgumentException(
          "password cannot be null/empty. Check Config.properties key: password." + getEnv());
    }

    return reqSpec.auth().preemptive().basic(userName, password);
  }

  // ===========================================================
  // PROJECT PATH
  // ===========================================================

  /**
   * Returns the current project root directory path.
   *
   * @return project path (System user.dir)
   */
  public static String getProjectPath() {
    return System.getProperty("user.dir");
  }


  /**
    * Loads Config.properties once when framework starts.
    */

   private static void loadConfigOnce() {
     String configPath = getProjectPath() + File.separator + "src" + File.separator + "test" + File.separator
         + "resources" + File.separator + "config" + File.separator + "Config.properties";

     try (InputStream is = new FileInputStream(configPath)) {
       properties.load(is);
       logger.info("Config loaded successfully: {}", configPath);
     } catch (Exception e) {
       logger.error("Unable to load Config.properties from {} | Reason: {}", configPath, e.getMessage());
     }
   }


  /**
   * Initializes RestAssured.baseURI based on env (dev/qa/uat/prod).
   *
   * Priority: 1) system property (Maven/CLI): -Denv=qa 2) Config.properties:
   * env=qa 3) DEFAULT_ENV
   */
  private static void initBaseUriByEnv() {

    String env = System.getProperty("env");
    if (env == null || env.trim().isEmpty())
      env = getProperty("env");
    if (env == null || env.trim().isEmpty())
      env = DEFAULT_ENV;

    env = env.trim().toLowerCase();

    String baseUriKey = "base.uri." + env;
    String baseUri = getProperty(baseUriKey);

    if (baseUri == null || baseUri.trim().isEmpty()) {
      baseUri = DEFAULT_BASE_URI;
      logger.warn("Base URI not found for key '{}' -> using DEFAULT_BASE_URI: {}", baseUriKey, baseUri);
    }

    RestAssured.baseURI = baseUri;
    logger.info("ENV Selected: {}", env);
    logger.info("RestAssured.baseURI initialized: {}", RestAssured.baseURI);
  }

  // ===========================================================
  // CONFIG GETTERS
  // ===========================================================

  /**
   * Returns property value from Config.properties.
   *
   * @param key property key
   * @return property value
   */
  public static String getProperty(String key) {
    return properties.getProperty(key);
  }

  /**
   * Returns selected environment name.
   *
   * @return env name (dev/qa/uat/prod)
   */
  public static String getEnv() {
    String env = System.getProperty("env");
    if (env == null || env.trim().isEmpty())
      env = getProperty("env");
    if (env == null || env.trim().isEmpty())
      env = DEFAULT_ENV;
    return env.trim().toLowerCase();
  }

  /**
   * Gets environment-based username (example key: userName.qa).
   *
   * @return username for selected env
   */
  public static String getUserName() {
    return getProperty("userName." + getEnv());
  }

  /**
   * Gets environment-based password (example key: password.qa).
   *
   * @return password for selected env
   */
  public static String getPassword() {
    return getProperty("password." + getEnv());
  }

  /**
   * Gets JSON report output path from config.
   *
   * @return jsonpath (example: target/Output.json)
   */
  public static String getJsonOutputPath() {
    return getProperty("jsonpath");
  }

  /**
   * Gets JVM report folder path from config.
   *
   * @return jvmPath (example: target)
   */
  public static String getJvmReportPath() {
    return getProperty("jvmPath");
  }

  // ===========================================================
  // REQUEST INITIALIZATION
  // ===========================================================

  /**
   * Initializes request with JSON defaults. ContentType = JSON, Accept = JSON
   */
  public void initRequest() {
    reqSpec = RestAssured.given().contentType(ContentType.JSON).accept(ContentType.JSON);
  }

  /**
   * Initializes request with custom content-type and accept-type.
   *
   * @param contentType request content type
   * @param acceptType  response accept type
   */
  public void initRequest(ContentType contentType, ContentType acceptType) {
    reqSpec = RestAssured.given();
    if (contentType != null)
      reqSpec.contentType(contentType);
    if (acceptType != null)
      reqSpec.accept(acceptType);
  }

  /**
   * Ensures request is initialized (null-safe).
   */
  private void ensureRequestInitialized() {
    if (reqSpec == null) {
      initRequest();
      logger.debug("Request auto-initialized (initRequest was missed).");
    }
  }

  /**
   * Clears request and response objects. Call this in @After hook to avoid data
   * carryover between scenarios.
   */
  public void clear() {
    reqSpec = null;
    response = null;
  }

  // ===========================================================
  // HEADERS
  // ===========================================================

  /**
   * Adds a single header to the request.
   *
   * @param key   header name
   * @param value header value
   */
  public void addHeader(String key, String value) {
    ensureRequestInitialized();
    reqSpec.header(key, value);
  }

  /**
   * Adds multiple headers to the request.
   *
   * @param headers Rest-Assured Headers object
   */
  public void addHeaders(Headers headers) {
    ensureRequestInitialized();
    reqSpec.headers(headers);
  }

  // ===========================================================
  // PAYLOAD
  // ===========================================================

  /**
   * Adds String payload to request body.
   *
   * @param body json string payload
   */
  public void addPayload(String body) {
    ensureRequestInitialized();
    reqSpec.body(body);
  }

  /**
   * Adds POJO/Object payload to request body (Rest-Assured serializes it).
   *
   * @param body payload object
   */
  public void addPayload(Object body) {
    ensureRequestInitialized();
    reqSpec.body(body);
  }
  
  // ✅ Add multipart file
  public void addFormData(String key, File file) {
  	ensureRequestInitialized();
       reqSpec.multiPart(key, file);
  }

  // ===========================================================
  // REQUEST EXECUTION
  // ===========================================================

  /**
   * Sends HTTP request based on method type and endpoint.
   *
   * @param type     HTTP method (GET/POST/PUT/PATCH/DELETE)
   * @param endpoint API endpoint (example: "/api/stateList")
   * @return response object
   */
  public Response sendRequest(String type, String endpoint) {
    ensureRequestInitialized();

    String method = type.toUpperCase();

    switch (method) {
    case "GET":
      response = reqSpec.get(endpoint);
      break;
    case "POST":
      response = reqSpec.post(endpoint);
      break;
    case "PUT":
      response = reqSpec.put(endpoint);
      break;
    case "PATCH":
      response = reqSpec.patch(endpoint);
      break;
    case "DELETE":
      response = reqSpec.delete(endpoint);
      break;
    default:
      throw new IllegalArgumentException("Invalid HTTP Method: " + type);
    }

    return response;
  }

  // ===========================================================
  // RESPONSE UTILS
  // ===========================================================

  /**
   * Returns HTTP status code.
   *
   * @param response Response object
   * @return status code
   */
  public int getStatusCode(Response response) {
    int code = response.getStatusCode();
    logger.info("Status Code: {}", code);
    return code;
  }

  /**
   * Returns response body as String.
   *
   * @param response Response object
   * @return response body string
   */
  public String getResBodyAsString(Response response) {
    return response.getBody().asString();
  }

  /**
   * Returns response body as pretty String.
   *
   * @param response Response object
   * @return pretty response body
   */
  public String getResBodyAsPrettyString(Response response) {
    return response.getBody().asPrettyString();
  }

  /**
   * Extracts value using JSONPath expression.
   *
   * @param response Response object
   * @param exp      JSONPath expression (example: "data.id")
   * @return extracted value as String (null if not present)
   */
  public String getJsonPath(Response response, String exp) {
    Object val = response.jsonPath().get(exp);
    return (val == null) ? null : val.toString();
  }

  // ===========================================================
  // LOGGING
  // ===========================================================

  /**
   * Logs the current request (headers, params, body).
   */
  public void logRequest() {
    ensureRequestInitialized();
    reqSpec.log().all();
  }

  /**
   * Logs the last response (status, headers, body).
   */
  public void logResponse() {
    if (response != null) {
      response.then().log().all();
    } else {
      logger.warn("Response is null. Nothing to log.");
    }
  }
}
