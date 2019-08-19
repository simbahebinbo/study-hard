package com.exam;

import lombok.extern.slf4j.Slf4j;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

@Slf4j
public final class EchoWebSocketListener extends WebSocketListener {

  private static final int NORMAL_CLOSURE_STATUS = 1000;

  @Override
  public void onOpen(WebSocket webSocket, Response response) {
    webSocket.send("Knock, knock!");
    webSocket.send("Hello!");
    webSocket.send(ByteString.decodeHex("deadbeef"));
    webSocket.close(NORMAL_CLOSURE_STATUS, "Goodbye!");
  }

  @Override
  public void onMessage(WebSocket webSocket, String text) {
    log.info("Receiving: " + text);
  }

  @Override
  public void onMessage(WebSocket webSocket, ByteString bytes) {
    log.info("Receiving: " + bytes.hex());
  }

  @Override
  public void onClosing(WebSocket webSocket, int code, String reason) {
    webSocket.close(NORMAL_CLOSURE_STATUS, null);
    log.info("Closing: " + code + " " + reason);
  }

  @Override
  public void onFailure(WebSocket webSocket, Throwable t, Response response) {
    t.printStackTrace();
  }

}

