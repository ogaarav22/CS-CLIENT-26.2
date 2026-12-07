package csclint.client

import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents
import net.minecraft.client.gui.screens.TitleScreen
import net.minecraft.client.gui.screens.Screen
import net.minecraft.client.gui.components.Button
import net.minecraft.network.chat.Component

object CSCLIENT262Client : ClientModInitializer {

    override fun onInitializeClient() {
        println("CS CLIENT 26.2 initialized!")

        ScreenEvents.AFTER_INIT.register { client, screen, width, height ->
            if (screen is TitleScreen) {
                screen.addRenderableWidget(
                    Button.builder(Component.literal("CS CLIENT")) {
                        client.setScreen(CSClientPanel(screen))
                    }
                    .bounds(width / 2 - 100, height / 4 + 100, 200, 25)
                    .build()
                )
            }
        }
    }
}

class CSClientPanel(
    private val parent: Screen
) : Screen(Component.literal("CS CLIENT")) {

    override fun init() {
        addRenderableWidget(
            Button.builder(Component.literal("Back to Menu")) {
                minecraft?.setScreen(parent)
            }
            .bounds(width / 2 - 100, height / 2 + 30, 200, 25)
            .build()
        )
    }

    override fun render(
        graphics: net.minecraft.client.gui.GuiGraphics,
        mouseX: Int,
        mouseY: Int,
        delta: Float
    ) {
        super.render(graphics, mouseX, mouseY, delta)

        graphics.drawCenteredString(
            font,
            "CS CLIENT",
            width / 2,
            height / 2 - 30,
            0x55FF55
        )

        graphics.drawCenteredString(
            font,
            "Minecraft 26.2",
            width / 2,
            height / 2,
            0xFFFFFF
        )
    }
}
