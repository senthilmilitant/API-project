package com.omrbranch.objectmanager;

import com.omrbranch.payload.AddressPayload;

public class PayloadObjectManager {
  private static PayloadObjectManager pom;
  private AddressPayload addressPayload;

  private PayloadObjectManager() {
  }

  public static PayloadObjectManager getPayloadInstance() {
    if (pom == null) {
      pom = new PayloadObjectManager();
    }
    return pom;
  }

  public AddressPayload getAddressPayload() {
    return (addressPayload == null) ? addressPayload = new AddressPayload() : addressPayload;
  }

}
