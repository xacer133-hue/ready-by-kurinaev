package dev.dimasik.client.system;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.world.item.ItemStack;

public class GlobalStateCache {
   public static HashMap<String, Boolean> map = new HashMap<>();
   public static HashMap<String, Boolean> map2 = new HashMap<>();
   public static HashMap<String, Boolean> map3 = new HashMap<>();
   public static HashMap<String, Integer> map4 = new HashMap<>();
   public static HashMap<String, Object> map5 = new HashMap<>();
   public static HashMap<String, Boolean> map6 = new HashMap<>();
   public static final HashMap<String, Object> map7 = new HashMap<>();
   public static final List<ScriptedParticle> scriptedParticleList = new ArrayList<>();
   public static final ItemTransformAnimation animation = new ItemTransformAnimation();
   public static final ScriptStringList scriptStringList = new ScriptStringList();
   public static ItemStack itemStack = ItemStack.EMPTY;
   public static ItemStack itemStack2 = ItemStack.EMPTY;
   public static ItemStack itemStack3 = ItemStack.EMPTY;
}
