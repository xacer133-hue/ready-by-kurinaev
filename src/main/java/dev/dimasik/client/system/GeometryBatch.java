package dev.dimasik.client.system;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;

public interface GeometryBatch {
   VertexConsumer getConsumer(RenderType var1);

   static GeometryBatch.GeometryBatchImpl getImpl() {
      return GeometryBatch.GeometryDrawCall.geometryBatchImpl;
   }

   final class GeometryDrawCall {
      public static final GeometryBatch.GeometryBatchImpl geometryBatchImpl = new GeometryBatch.GeometryBatchImpl();
   }

   final class GeometryBatchImpl implements AutoCloseable, GeometryBatch {
      public final StagedVertexBuffer stagedVertexBuffer;
      public final List<Draw> drawList;
      public final List<PreparedRenderType> preparedRenderTypeList;
      public RenderType renderType;
      public Draw draw;
      public static final int TEXT_1 = 786432;
      public static final String DIMASIK_GEOMETRY = "Dimasik geometry";

      @Override
      public VertexConsumer getConsumer(RenderType var1) {
         if (this.renderType != var1 || this.draw == null || !var1.canConsolidateConsecutiveGeometry()) {
            this.renderType = var1;
            this.draw = this.stagedVertexBuffer
               .appendDraw(var1.format(), var1.primitiveTopology(), var1.sortOnUpload() ? RenderSystem.getProjectionType().vertexSorting() : null);
            this.drawList.add(this.draw);
            this.preparedRenderTypeList.add(var1.prepare());
         }

         return this.stagedVertexBuffer.getVertexBuilder(this.draw);
      }

      public void flush(RenderType var1) {
         this.flush();
      }

      public void endFrame() {
         this.flush();
         this.stagedVertexBuffer.endFrame();
      }

      public GeometryBatchImpl() {
         this.stagedVertexBuffer = new StagedVertexBuffer(() -> DIMASIK_GEOMETRY, TEXT_1);
         this.drawList = new ArrayList<>();
         this.preparedRenderTypeList = new ArrayList<>();
      }

      @Override
      public void close() {
         this.stagedVertexBuffer.close();
         this.drawList.clear();
         this.preparedRenderTypeList.clear();
         this.renderType = null;
         this.draw = null;
      }

      public void flush() {
         if (!this.drawList.isEmpty()) {
            try {
               this.stagedVertexBuffer.upload();

               for (int var1 = 0; var1 < this.drawList.size(); var1++) {
                  ExecuteInfo var2 = this.stagedVertexBuffer.getExecuteInfo(this.drawList.get(var1));
                  if (var2 != null) {
                     this.preparedRenderTypeList.get(var1).drawFromBuffer(var2);
                  }
               }
            } finally {
               this.stagedVertexBuffer.endDraw();
               this.drawList.clear();
               this.preparedRenderTypeList.clear();
               this.renderType = null;
               this.draw = null;
            }
         }
      }
   }
}
