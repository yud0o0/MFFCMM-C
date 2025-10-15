package com.mffcmmc;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class MFFCMMCClient implements ClientModInitializer {
	private static KeyBinding keyBinding;
	@Override
	public void onInitializeClient() {
		keyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"flycheat",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_RIGHT_CONTROL,
				"MFFCMM-C"
		));
		MFFCMMC.LOGGER.info("hellofuckingjava");
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.wasPressed()) {
				float accel = 2f;
				Vec3d dir = client.player.getRotationVecClient();
				Vec3d vel = client.player.getVelocity();
				client.player.setVelocity(
						vel.x+dir.x*accel,
						vel.y+dir.y*accel,
						vel.z+dir.z*accel
				);
			}
		});
	}
}