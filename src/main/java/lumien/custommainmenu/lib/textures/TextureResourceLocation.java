package lumien.custommainmenu.lib.textures;

import java.io.IOException;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

import lumien.custommainmenu.util.WebPSupport;

public class TextureResourceLocation extends ResourceLocation implements ITexture {

    static {
        WebPSupport.init();
    }

    private ResourceLocation resolvedLocation;
    private boolean resolved = false;

    public TextureResourceLocation(String resourceString) {
        super(resourceString);
    }

    public ResourceLocation getResolvedLocation() {
        if (!resolved) {
            resolvedLocation = resolve(this);
            resolved = true;
        }
        return resolvedLocation;
    }

    public void resetResolved() {
        this.resolved = false;
        this.resolvedLocation = null;
    }

    @Override
    public void bind() {
        Minecraft.getMinecraft().renderEngine.bindTexture(getResolvedLocation());
    }

    public static ResourceLocation resolve(ResourceLocation loc) {
        try {
            Minecraft mc = Minecraft.getMinecraft();
            if (mc == null) return loc;
            IResourceManager rm = mc.getResourceManager();
            if (rm == null) return loc;

            try {
                rm.getResource(loc);
                return loc;
            } catch (IOException notFound) {
                String path = loc.getResourcePath();
                if (path.endsWith(".png")) {
                    ResourceLocation webpLoc = new ResourceLocation(
                            loc.getResourceDomain(),
                            path.substring(0, path.length() - 4) + ".webp");
                    try {
                        rm.getResource(webpLoc);
                        return webpLoc;
                    } catch (IOException ignored) {}
                } else if (path.endsWith(".webp")) {
                    ResourceLocation pngLoc = new ResourceLocation(
                            loc.getResourceDomain(),
                            path.substring(0, path.length() - 5) + ".png");
                    try {
                        rm.getResource(pngLoc);
                        return pngLoc;
                    } catch (IOException ignored) {}
                } else {
                    ResourceLocation webpLoc = new ResourceLocation(loc.getResourceDomain(), path + ".webp");
                    try {
                        rm.getResource(webpLoc);
                        return webpLoc;
                    } catch (IOException ignored) {}
                    ResourceLocation pngLoc = new ResourceLocation(loc.getResourceDomain(), path + ".png");
                    try {
                        rm.getResource(pngLoc);
                        return pngLoc;
                    } catch (IOException ignored) {}
                }
            }
        } catch (Throwable t) {
            // ignore and fallback
        }
        return loc;
    }
}
