package multidisplayfix.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import org.lwjgl.sdl.SDLVideo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InputConstants.class)
public abstract class InputConstantsMixin {

    @Inject(method = "releaseMouse", at = @At("TAIL"))
    private static void onReleaseMouse(Window window, double xpos, double ypos, CallbackInfo ci) {
        Screen screen = Minecraft.getInstance().gui.screen();
        SDLVideo.SDL_SetWindowMouseGrab(window.handle(), !(screen instanceof ChatScreen) && !(screen instanceof PauseScreen));
    }
}