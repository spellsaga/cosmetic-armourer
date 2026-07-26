package com.reviyel.cosmeticarmourer.events;

import moe.plushie.armourers_workshop.common.network.PacketHandler;
import moe.plushie.armourers_workshop.common.network.messages.client.MessageClientKeyPress;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModEvents {

    public static final ResourceLocation WARDROBE_ICON = new ResourceLocation("cosmeticarmourer:textures/gui/cosarmorinventory.png");

    @SubscribeEvent
    public void onGuiInit(GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof GuiInventory || event.getGui() instanceof GuiContainerCreative) {
            GuiContainer gui = (GuiContainer) event.getGui();
            int x = gui.getGuiLeft() + 65;
            int y = gui.getGuiTop() + 67;
            
            // Adjust slightly if you want, but survival uses 65, 67.
            if (event.getGui() instanceof GuiContainerCreative) {
                x = gui.getGuiLeft() + 96;
                y = gui.getGuiTop() + 39;
            }
            
            event.getButtonList().add(new GuiWardrobeButton(1845, x, y));
        }
    }

    @SubscribeEvent
    public void onGuiAction(GuiScreenEvent.ActionPerformedEvent.Post event) {
        if (event.getGui() instanceof GuiInventory || event.getGui() instanceof GuiContainerCreative) {
            if (event.getButton().id == 1845) {
                if (event.getGui() instanceof GuiContainerCreative) {
                    int tab = 0;
                    try {
                        java.lang.reflect.Field f = GuiContainerCreative.class.getDeclaredField("selectedTabIndex");
                        f.setAccessible(true);
                        tab = f.getInt(null);
                    } catch (Exception e) {
                        try {
                            java.lang.reflect.Field f = GuiContainerCreative.class.getDeclaredField("field_147058_w");
                            f.setAccessible(true);
                            tab = f.getInt(null);
                        } catch (Exception e2) {}
                    }
                    if (tab != net.minecraft.creativetab.CreativeTabs.INVENTORY.getTabIndex()) {
                        return; // Don't trigger action if not on survival tab
                    }
                }
                // Ao clicar, envia o pacote do Armourer's Workshop para abrir o guarda-roupa
                PacketHandler.networkWrapper.sendToServer(new MessageClientKeyPress(MessageClientKeyPress.Button.OPEN_WARDROBE));
            }
        }
    }

    public static class GuiWardrobeButton extends GuiButton {

        public GuiWardrobeButton(int buttonId, int x, int y) {
            super(buttonId, x, y, 10, 10, "");
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY, float partialTicks) {
            if (mc.currentScreen instanceof GuiContainerCreative) {
                int tab = 0;
                try {
                    java.lang.reflect.Field f = GuiContainerCreative.class.getDeclaredField("selectedTabIndex");
                    f.setAccessible(true);
                    tab = f.getInt(null);
                } catch (Exception e) {
                    try {
                        java.lang.reflect.Field f = GuiContainerCreative.class.getDeclaredField("field_147058_w");
                        f.setAccessible(true);
                        tab = f.getInt(null);
                    } catch (Exception e2) {}
                }
                if (tab != net.minecraft.creativetab.CreativeTabs.INVENTORY.getTabIndex()) {
                    return; // Don't draw if not on survival tab
                }
            }
        
            if (this.visible) {
                mc.getTextureManager().bindTexture(WARDROBE_ICON);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                this.hovered = mouseX >= this.x && mouseY >= this.y && mouseX < this.x + this.width && mouseY < this.y + this.height;
                
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                GlStateManager.blendFunc(org.lwjgl.opengl.GL11.GL_SRC_ALPHA, org.lwjgl.opengl.GL11.GL_ONE_MINUS_SRC_ALPHA);
                
                if (this.hovered) {
                    this.drawTexturedModalRect(this.x, this.y, 10, 166, 10, 10);
                } else {
                    this.drawTexturedModalRect(this.x, this.y, 0, 166, 10, 10);
                }
            }
        }
    }
}


