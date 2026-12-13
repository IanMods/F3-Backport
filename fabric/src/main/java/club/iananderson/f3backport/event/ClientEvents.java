package club.iananderson.f3backport.event;

import club.iananderson.f3backport.client.gui.components.debug.NewDebugScreenOverlay;
import club.iananderson.f3backport.client.keybinds.DebugKeyBinds;
import club.iananderson.f3backport.client.overlay.FabricNewDebugHudOverlay;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;

public class ClientEvents {
  private ClientEvents() {
  }

  // Key Bindings
  private static void registerKeyMappings() {
    DebugKeyBinds.keyDebugOptions = KeyBindingHelper.registerKeyBinding(DebugKeyBinds.keyDebugOptions);
  }

  private static void registerKeyInputs() {
    ClientTickEvents.END_CLIENT_TICK.register(client -> DebugKeyBinds.optionsKeyInput());
  }

  private static void registerHud() {
    FabricNewDebugHudOverlay.init();
  }

  public static void register() {
    registerKeyMappings();
    registerKeyInputs();
    registerHud();
    ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
      ScreenKeyboardEvents.afterKeyRelease(screen).register((currentScreen, key, scanCode, modifiers) ->
          DebugKeyBinds.onScreenKeyReleased(key, scanCode));
      ScreenEvents.afterRender(screen).register((currentScreen, graphics, mouseX, mouseY, tickDelta) ->
          NewDebugScreenOverlay.renderOutsideWorld(graphics));
    });
  }
}
