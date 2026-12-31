package lumien.custommainmenu.configuration.elements;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import lumien.custommainmenu.configuration.GuiConfig;
import lumien.custommainmenu.lib.textures.ITexture;

public class Slideshow extends Element {

    public ITexture[] ressources;
    public int displayDuration;
    private int counter;
    public int fadeDuration;
    private boolean fading = false;
    public boolean loop = true;

    public Slideshow(GuiConfig parent, String[] images) {
        super(parent);
        this.ressources = new ITexture[images.length];
        this.displayDuration = 60;
        this.counter = 0;
        this.fadeDuration = 20;
        for (int i = 0; i < images.length; ++i) {
            this.ressources[i] = GuiConfig.getWantedTexture(images[i]);
        }
    }

    public void shuffle() {
        List<ITexture> list = Arrays.asList(this.ressources);
        Collections.shuffle(list);
    }

    public void update() {
        ++this.counter;
        this.fading = !this.finished()
                && this.counter % (this.displayDuration + this.fadeDuration) > this.displayDuration;
    }

    public void restart() {
        this.counter = 0;
        this.fading = false;
    }

    private boolean finished() {
        return !this.loop && this.counter / (this.displayDuration + this.fadeDuration) >= this.ressources.length - 1;
    }

    public boolean fading() {
        return this.fading;
    }

    public float getAlphaFade(float partial) {
        float counterProgress = ((float) this.counter + partial) % (float) (this.displayDuration + this.fadeDuration)
                - (float) this.displayDuration;
        float durationTeiler = 1.0f / (float) this.fadeDuration;
        return durationTeiler * counterProgress;
    }

    public float getCurrentResource1Age(float partial) {
        int cycleDuration = this.displayDuration + this.fadeDuration;
        float age = ((float) this.counter + partial) % (float) cycleDuration;
        if (this.counter >= cycleDuration) {
            age += this.fadeDuration;
        }
        return age;
    }

    public float getCurrentResource2Age(float partial) {
        return ((float) this.counter + partial) % (float) (this.displayDuration + this.fadeDuration)
                - (float) this.displayDuration;
    }

    public int getCurrentResource1AnimationVariant() {
        return this.counter / (this.displayDuration + this.fadeDuration) % 5;
    }

    public int getCurrentResource2AnimationVariant() {
        return (this.counter / (this.displayDuration + this.fadeDuration) + 1) % 5;
    }

    public int getAnimationDuration() {
        return this.displayDuration + 2 * this.fadeDuration;
    }

    public ITexture getCurrentResource1() {
        if (this.finished()) return this.ressources[this.ressources.length - 1];
        int index = this.counter / (this.displayDuration + this.fadeDuration) % this.ressources.length;
        return this.ressources[index];
    }

    public ITexture getCurrentResource2() {
        if (this.fading) {
            int index = (this.counter + this.fadeDuration) / (this.displayDuration + this.fadeDuration)
                    % this.ressources.length;
            return this.ressources[index];
        }
        return null;
    }
}
