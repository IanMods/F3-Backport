package club.iananderson.f3backport.client.keybinds;

import club.iananderson.f3backport.client.gui.screens.MainOptionsScreen;
import club.iananderson.f3backport.config.F3BackportClient;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Type;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

public class DebugKeyBinds {
  public static KeyMapping keyDebugOverlay = new KeyMapping("key.f3backport.debug.overlay", Type.KEYSYM,
                                                            InputConstants.KEY_F3, "key.category.f3backport.debug");
  public static KeyMapping keyDebugFpsCharts = new KeyMapping("key.f3backport.debug.fpsCharts", Type.KEYSYM,
                                                              InputConstants.KEY_LALT, "key.category.f3backport.debug");
  public static KeyMapping keyDebugNetworkCharts = new KeyMapping("key.f3backport.debug.networkCharts", Type.KEYSYM,
                                                                  InputConstants.KEY_3,
                                                                  "key.category.f3backport.debug");
  public static KeyMapping keyDebugProfilingChart = new KeyMapping("key.f3backport.debug.profilingChart", Type.KEYSYM,
                                                                   InputConstants.KEY_LSHIFT,
                                                                   "key.category.f3backport.debug");
  public static KeyMapping keyDebugOptions = new KeyMapping("key.f3backport.debug.debugOptions", Type.KEYSYM,
                                                            InputConstants.KEY_DELETE, "key.category.f3backport.debug");

  public DebugKeyBinds() {
  }

  public static void onScreenKeyReleased(int key, int scanCode) {
    Minecraft minecraft = Minecraft.getInstance();
    if (minecraft.level == null && keyDebugOverlay.matches(key, scanCode) && F3BackportClient.getEnableMod()) {
      minecraft.options.renderDebug = !minecraft.options.renderDebug;
      minecraft.options.renderDebugCharts = false;
      minecraft.options.renderFpsChart = false;
    }
  }

  public static void optionsKeyInput() {
    if (keyDebugOptions.consumeClick()) {
      MainOptionsScreen.getInstance(null).open();
    }
  }
}
