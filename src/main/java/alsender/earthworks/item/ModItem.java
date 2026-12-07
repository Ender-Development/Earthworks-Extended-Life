package alsender.earthworks.item;

import alsender.earthworks.main.Earthworks;
import alsender.earthworks.main.registry.ItemRegistry;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IForgeRegistry;

/**
 * Created by alsender on 12/30/16.
 */
public class ModItem extends Item {

    public ModItem(IForgeRegistry<Item> registry, String name) {
        setCreativeTab(Earthworks.creativeTab);
        setRegistryName("item_" + name);
        setTranslationKey(Earthworks.MODID + ".item_" + name);
        registry.register(this);
    }

    @Override
    public boolean onEntityItemUpdate(EntityItem e) {
        final World w = e.getEntityWorld();
        final ResourceLocation n = this.getRegistryName();

        // Craft with water in-world
        if(!w.isRemote && n != null && e.isInWater()) {
            if(n.equals(ItemRegistry.item_dirt.getRegistryName())) {
                e.setItem(new ItemStack(ItemRegistry.item_mud, e.getItem().getCount()));
                e.setDefaultPickupDelay();
            }
            else if(n.equals(ItemRegistry.item_quicklime.getRegistryName())) {
                e.setItem(new ItemStack(ItemRegistry.item_slaked_lime, e.getItem().getCount()));
                e.setDefaultPickupDelay();
            }
        }
        return false;
    }

    @SideOnly(Side.CLIENT)
    public void initModel() {
        ModelLoader.setCustomModelResourceLocation(this, 0, new ModelResourceLocation(getRegistryName(), "inventory"));
    }
}
