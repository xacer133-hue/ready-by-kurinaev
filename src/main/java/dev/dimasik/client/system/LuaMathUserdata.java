package dev.dimasik.client.system;

import java.util.HashMap;
import java.util.Map;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleUnaryOperator;
import java.util.function.Function;
import net.minecraft.client.player.AbstractClientPlayer;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaUserdata;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;

public final class LuaMathUserdata extends LuaUserdata {
   private final LuaValue luaValue;
   private final LuaTable luaTable = new LuaTable();
   private final Map<LuaValue, LuaValue> map = new HashMap<>();
   private static final String GET = "get";
   private static final String GET2 = "get";
   private static final String SIN = "sin";
   private static final String COS = "cos";
   private static final String FLOOR = "floor";
   private static final String ABS = "abs";
   private static final String CEIL = "ceil";
   private static final String ROUND = "round";
   private static final String POW = "pow";
   private static final String CLAMP = "clamp";
   private static final String LERP = "lerp";
   private static final String EASEINOUTBACK = "easeInOutBack";
   private static final String EASEINSINE = "easeInSine";
   private static final String EASEOUTSINE = "easeOutSine";
   private static final String EASEINOUTSINE = "easeInOutSine";
   private static final String EASEINQUAD = "easeInQuad";
   private static final String EASEOUTQUAD = "easeOutQuad";
   private static final String EASEINOUTQUAD = "easeInOutQuad";
   private static final String EASEINCUBIC = "easeInCubic";
   private static final String EASEOUTCUBIC = "easeOutCubic";
   private static final String EASEINOUTCUBIC = "easeInOutCubic";
   private static final String EASEINQUART = "easeInQuart";
   private static final String EASEOUTQUART = "easeOutQuart";
   private static final String EASEINOUTQUART = "easeInOutQuart";
   private static final String EASEINQUINT = "easeInQuint";
   private static final String EASEOUTQUINT = "easeOutQuint";
   private static final String EASEINOUTQUINT = "easeInOutQuint";
   private static final String EASEINEXPO = "easeInExpo";
   private static final String EASEOUTEXPO = "easeOutExpo";
   private static final String EASEINOUTEXPO = "easeInOutExpo";
   private static final String EASEINCIRC = "easeInCirc";
   private static final String EASEOUTCIRC = "easeOutCirc";
   private static final String EASEINOUTCIRC = "easeInOutCirc";
   private static final String EASEINBACK = "easeInBack";
   private static final String EASEOUTBACK = "easeOutBack";
   private static final String EASEINELASTIC = "easeInElastic";
   private static final String EASEOUTELASTIC = "easeOutElastic";
   private static final String EASEINOUTELASTIC = "easeInOutElastic";
   private static final String EASEOUTBOUNCE = "easeOutBounce";
   private static final String EASEINBOUNCE = "easeInBounce";
   private static final String EASEINOUTBOUNCE = "easeInOutBounce";
   private static final String CUBICEASE = "cubicEase";
   private static final String GETHEALTH = "getHealth";
   private static final String ISSNEAKING = "isSneaking";
   private static final String ISONGROUND = "isOnGround";
   private static final String ISSWIMMING = "isSwimming";
   private static final String ISCLIMBING = "isClimbing";
   private static final String ISCRAWLING = "isCrawling";
   private static final String ISSUBMERGEDINWATER = "isSubmergedInWater";
   private static final String ISTOUCHINGWATER = "isTouchingWater";
   private static final String ISUSINGSPYGLASS = "isUsingSpyglass";
   private static final String ISUSINGRIPTIDE = "isUsingRiptide";
   private static final String GETX = "getX";
   private static final String GETY = "getY";
   private static final String GETZ = "getZ";
   private static final String GETXSPEED = "getXSpeed";
   private static final String GETYSPEED = "getYSpeed";
   private static final String GETZSPEED = "getZSpeed";
   private static final String GETSPEED = "getSpeed";
   private static final String ISUSINGITEM = "isUsingItem";
   private static final String GETYAW = "getYaw";
   private static final String GETPITCH = "getPitch";
   private static final String GETMAINITEM = "getMainItem";
   private static final String GETOFFHANDITEM = "getOffhandItem";
   private static final String GETACTIVEHAND = "getActiveHand";
   private static final String GETAGE = "getAge";
   private static final String GETSWINGCOUNT = "getSwingCount";

   public static LuaValue createUserdata(Object var0) {
      return new LuaMathUserdata(var0);
   }

   private void ternary(String var1, final LuaMathUserdata.LuaTernaryFunction var2) {
      final LuaValue var3 = this.luaValue.get(var1);
      this.luaTable
         .set(
            var1,
            new VarArgFunction() {
               public Varargs invoke(Varargs var1) {
                  if (var1.arg1().touserdata() == LuaMathUserdata.this.m_instance
                     && var1.narg() == 4
                     && var1.arg(2).isnumber()
                     && var1.arg(3).isnumber()
                     && var1.arg(4).isnumber()) {
                     try {
                        return valueOf(var2.apply(var1.arg(2).todouble(), var1.arg(3).todouble(), var1.arg(4).todouble()));
                     } catch (RuntimeException var3x) {
                        throw new LuaError(var3x);
                     }
                  } else {
                     return var3.invoke(var1);
                  }
               }
            }
         );
   }

   public void set(LuaValue var1, LuaValue var2) {
      this.luaValue.set(var1, var2);
      this.map.remove(var1);
   }

   public LuaValue get(LuaValue var1) {
      LuaValue var2 = this.luaTable.rawget(var1);
      if (!var2.isnil()) {
         return var2;
      }

      var2 = this.map.get(var1);
      if (var2 != null) {
         return var2;
      }

      LuaValue var3 = this.luaValue.get(var1);
      if (var3.isfunction()) {
         if (this.map.size() >= 256) {
            this.map.clear();
         }

         this.map.put(var1, var3);
      }

      return var3;
   }

   private void player(String var1, final Function<AbstractClientPlayer, Object> var2) {
      final LuaValue var3 = this.luaValue.get(var1);
      this.luaTable.set(var1, new TwoArgFunction() {
         public LuaValue call(LuaValue var1, LuaValue var2x) {
            if (var1.touserdata() == LuaMathUserdata.this.m_instance && var2x.isuserdata(AbstractClientPlayer.class)) {
               try {
                  return CoerceJavaToLua.coerce(var2.apply((AbstractClientPlayer)var2x.touserdata()));
               } catch (RuntimeException var4) {
                  throw new LuaError(var4);
               }
            } else {
               return var3.call(var1, var2x);
            }
         }
      });
   }

   private void binary(String var1, final DoubleBinaryOperator var2) {
      final LuaValue var3 = this.luaValue.get(var1);
      this.luaTable
         .set(
            var1,
            new ThreeArgFunction() {
               public LuaValue call(LuaValue var1, LuaValue var2x, LuaValue var3x) {
                  return (LuaValue)(var1.touserdata() == LuaMathUserdata.this.m_instance && var2x.isnumber() && var3x.isnumber()
                     ? valueOf(var2.applyAsDouble(var2x.todouble(), var3x.todouble()))
                     : var3.call(var1, var2x, var3x));
               }
            }
         );
   }

   private void unary(String var1, final DoubleUnaryOperator var2) {
      final LuaValue var3 = this.luaValue.get(var1);
      this.luaTable
         .set(
            var1,
            new TwoArgFunction() {
               public LuaValue call(LuaValue var1, LuaValue var2x) {
                  return (LuaValue)(var1.touserdata() == LuaMathUserdata.this.m_instance && var2x.isnumber()
                     ? valueOf(var2.applyAsDouble(var2x.todouble()))
                     : var3.call(var1, var2x));
               }
            }
         );
   }

   private LuaMathUserdata(Object var1) {
      super(var1);
      this.luaValue = CoerceJavaToLua.coerce(var1);
      if (var1 instanceof ItemApi var2) {
         final LuaValue var3 = this.luaValue.get(GET);
         final HashMap var4 = new HashMap();
         this.luaTable.set(GET2, new TwoArgFunction() {
            public LuaValue call(LuaValue var1, LuaValue var2x) {
               if (var1.touserdata() == LuaMathUserdata.this.m_instance && var2x.type() == 4) {
                  LuaValue var3x = (LuaValue)var4.get(var2x);
                  if (var3x != null) {
                     return var3x;
                  }

                  try {
                     var3x = CoerceJavaToLua.coerce(var2.getItem(var2x.tojstring()));
                  } catch (RuntimeException var5) {
                     throw new LuaError(var5);
                  }

                  if (var4.size() >= 2048) {
                     var4.clear();
                  }

                  var4.put(var2x, var3x);
                  return var3x;
               } else {
                  return var3.call(var1, var2x);
               }
            }
         });
      }

      if (var1 instanceof PoseApi var5) {
         this.unary(SIN, var5::sin);
         this.unary(COS, var5::cos);
         this.unary(FLOOR, var5::floor);
         this.unary(ABS, var5::absolute);
         this.unary(CEIL, var5::ceil);
         this.unary(ROUND, var5::round);
         this.binary(POW, var5::pow);
         this.ternary(CLAMP, var5::clamp);
         this.ternary(LERP, var5::lerp);
      }

      if (var1 instanceof EasingApi var6) {
         this.unary(EASEINOUTBACK, var6::easeInOutBack);
         this.unary(EASEINSINE, var6::easeInSine2);
         this.unary(EASEOUTSINE, var6::easeInSine);
         this.unary(EASEINOUTSINE, var6::easeInOutSine);
         this.unary(EASEINQUAD, var6::square);
         this.unary(EASEOUTQUAD, var6::easeOutQuad2);
         this.unary(EASEINOUTQUAD, var6::easeInExpo);
         this.unary(EASEINCUBIC, var6::easeInCubic);
         this.unary(EASEOUTCUBIC, var6::easeOutCubic3);
         this.unary(EASEINOUTCUBIC, var6::easeInOutCubic);
         this.unary(EASEINQUART, var6::easeInQuart2);
         this.unary(EASEOUTQUART, var6::easeOutCubic);
         this.unary(EASEINOUTQUART, var6::easeInQuart);
         this.unary(EASEINQUINT, var6::easeInQuint);
         this.unary(EASEOUTQUINT, var6::easeOutCubic2);
         this.unary(EASEINOUTQUINT, var6::easeInOut3);
         this.unary(EASEINEXPO, var6::easeOutExpo);
         this.unary(EASEOUTEXPO, var6::easeOutExpo2);
         this.unary(EASEINOUTEXPO, var6::easeInOutExpo);
         this.unary(EASEINCIRC, var6::easeOutQuad);
         this.unary(EASEOUTCIRC, var6::easeOutCirc);
         this.unary(EASEINOUTCIRC, var6::easeInOutSine2);
         this.unary(EASEINBACK, var6::easeOutCubic5);
         this.unary(EASEOUTBACK, var6::easeOutBack);
         this.unary(EASEINELASTIC, var6::easeInOutElastic);
         this.unary(EASEOUTELASTIC, var6::easeOutElastic);
         this.unary(EASEINOUTELASTIC, var6::easeInOutElastic2);
         this.unary(EASEOUTBOUNCE, var6::easeInOut2);
         this.unary(EASEINBOUNCE, var6::easeOutBack3);
         this.unary(EASEINOUTBOUNCE, var6::easeInOut);
         this.unary(CUBICEASE, var6::smoothstep);
      }

      if (var1 instanceof PlayerApi var7) {
         this.player(GETHEALTH, var7::getHealth);
         this.player(ISSNEAKING, var7::isSneaking);
         this.player(ISONGROUND, var7::isOnGround);
         this.player(ISSWIMMING, var7::isSwimming);
         this.player(ISCLIMBING, var7::isOnClimbable);
         this.player(ISCRAWLING, var7::isCrawling);
         this.player(ISSUBMERGEDINWATER, var7::isUnderWater);
         this.player(ISTOUCHINGWATER, var7::isInWater);
         this.player(ISUSINGSPYGLASS, var7::isScoping);
         this.player(ISUSINGRIPTIDE, var7::isAutoSpinAttack);
         this.player(GETX, var7::getX);
         this.player(GETY, var7::getY);
         this.player(GETZ, var7::getZ);
         this.player(GETXSPEED, var7::getMotionX);
         this.player(GETYSPEED, var7::getVerticalSpeed);
         this.player(GETZSPEED, var7::getMotionZ);
         this.player(GETSPEED, var7::getSpeed);
         this.player(ISUSINGITEM, var7::isUsingItem);
         this.player(GETYAW, var7::getYaw);
         this.player(GETPITCH, var7::getPitch);
         this.player(GETMAINITEM, var7::getMainHand);
         this.player(GETOFFHANDITEM, var7::getOffhandItem);
         this.player(GETACTIVEHAND, var7::getUsedHand);
         this.player(GETAGE, var7::getTickCount);
         this.player(GETSWINGCOUNT, var7::getSwingCount);
      }
   }

   private interface LuaTernaryFunction {
      double apply(double var1, double var3, double var5);
   }
}
