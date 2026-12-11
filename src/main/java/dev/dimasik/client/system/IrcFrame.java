package dev.dimasik.client.system;

import com.google.gson.JsonObject;

public record IrcFrame(IrcFrameType opcode, JsonObject data) {
}
