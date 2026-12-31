package lumien.custommainmenu.configuration.elements;

import lumien.custommainmenu.configuration.GuiConfig;
import lumien.custommainmenu.lib.textures.ITexture;

public class Panorama extends Element {

    final String images;
    public final ITexture[] locations;
    public final boolean blur;
    public final boolean gradient;
    public boolean animate;
    public boolean synced;
    public int position;
    public int animationSpeed;
    public ITexture[] fadeLocations;
    public int fadeDelay;
    public int fadeDuration = 20;
    public float flash;
    private int fadeCounter;

    public Panorama(GuiConfig parent, String images, boolean blur, boolean gradient) {
        super(parent);
        this.images = images;
        this.blur = blur;
        this.gradient = gradient;
        this.animate = true;
        this.animationSpeed = 1;
        this.synced = false;
        this.locations = getTextures(images);
    }

    private static ITexture[] getTextures(String images) {
        ITexture[] textures = new ITexture[6];
        for (int i = 0; i < 6; ++i) {
            textures[i] = GuiConfig.getWantedTexture(images.replace("%c", i + ""));
        }
        return textures;
    }

    public void setFadeTo(String images) {
        this.fadeLocations = getTextures(images);
    }

    public void update() {
        ++this.fadeCounter;
    }

    public void restart() {
        this.fadeCounter = 0;
    }

    private float getFadeProgress(float partial) {
        if (this.fadeLocations == null) return 0.0f;
        float progress = (this.fadeCounter + partial - this.fadeDelay) / Math.max(1, this.fadeDuration);
        return Math.max(0.0f, Math.min(1.0f, progress));
    }

    public float getFade(float partial) {
        float progress = this.getFadeProgress(partial);
        return progress * progress * (3.0f - 2.0f * progress);
    }

    public float getFlash(float partial) {
        return this.flash * (float) Math.sin(this.getFadeProgress(partial) * Math.PI);
    }

    public void setAnimate(boolean animate) {
        this.animate = animate;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setAnimationSpeed(int animationSpeed) {
        this.animationSpeed = animationSpeed;
    }
}
