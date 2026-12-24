package com.verdantartifice.primalmagick.client.renderers.entity;

import com.google.common.collect.Sets;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.verdantartifice.primalmagick.client.renderers.entity.state.WhiteboardRenderState;
import com.verdantartifice.primalmagick.common.entities.misc.WhiteboardEntity;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.research.ResearchEntry;
import com.verdantartifice.primalmagick.common.research.keys.AbstractResearchKey;
import com.verdantartifice.primalmagick.common.research.keys.ResearchEntryKey;
import com.verdantartifice.primalmagick.common.tags.ResearchEntryTagsPM;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Entity renderer for an arcane whiteboard.
 *
 * @author Daedalus4096
 */
public class WhiteboardRenderer extends EntityRenderer<WhiteboardEntity, WhiteboardRenderState> {
    public static final SpriteId TEXTURE_BLANK = Sheets.BLOCK_ENTITIES_MAPPER.apply(ResourceUtils.loc("whiteboard/blank"));
    public static final SpriteId TEXTURE_FILLED = Sheets.BLOCK_ENTITIES_MAPPER.apply(ResourceUtils.loc("whiteboard/filled"));
    public static final SpriteId TEXTURE_UNLEARNED = Sheets.BLOCK_ENTITIES_MAPPER.apply(ResourceUtils.loc("whiteboard/unlearned"));
    public static final SpriteId TEXTURE_BACK = Sheets.BLOCK_ENTITIES_MAPPER.apply(ResourceUtils.loc("whiteboard/back"));

    private final TextureAtlasSprite blankSprite;
    private final TextureAtlasSprite filledSprite;
    private final TextureAtlasSprite unlearnedSprite;
    private final TextureAtlasSprite backSprite;

    public WhiteboardRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.blankSprite = context.getSprites().get(TEXTURE_BLANK);
        this.filledSprite = context.getSprites().get(TEXTURE_FILLED);
        this.unlearnedSprite = context.getSprites().get(TEXTURE_UNLEARNED);
        this.backSprite = context.getSprites().get(TEXTURE_BACK);
    }

    @Override
    public void submit(@NotNull WhiteboardRenderState state, @NotNull PoseStack poseStack,
                       @NotNull SubmitNodeCollector submitNodeCollector, @NotNull CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees((float)(180 - state.direction.get2DDataValue() * 90)));
        TextureAtlasSprite frontSprite = this.getFrontTexture(state);
        this.renderWhiteboard(poseStack, submitNodeCollector, RenderTypes.entitySolidZOffsetForward(this.backSprite.atlasLocation()),
                state.lightCoordsPerBlock, WhiteboardEntity.WIDTH, WhiteboardEntity.HEIGHT, frontSprite, this.backSprite);
        if (state.showTooltip) {
            this.renderTooltip(state, poseStack, submitNodeCollector, this.getTooltipLines(state));
        }
        poseStack.popPose();

        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    private TextureAtlasSprite getFrontTexture(@NotNull WhiteboardRenderState state) {
        return state.isBlank ? this.blankSprite : (state.hasUnlearned ? this.unlearnedSprite : this.filledSprite);
    }

    @Override
    @NotNull
    public WhiteboardRenderState createRenderState() {
        return new WhiteboardRenderState();
    }

    @Override
    public void extractRenderState(@NotNull WhiteboardEntity entity, @NotNull WhiteboardRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;

        Direction direction = entity.getDirection();
        state.direction = direction;
        state.isBlank = entity.getWhiteboardData().entries().isEmpty();
        state.partialTicks = partialTicks;

        if (player != null && player.isShiftKeyDown() && mc.hitResult instanceof EntityHitResult ehr && ehr.getEntity() == entity) {
            state.showTooltip = true;
            Set<Holder<ResearchEntry>> boardEntries = new HashSet<>(entity.getWhiteboardData().entries());
            int boardSize = boardEntries.size();

            // Retrieve all of the player's eligible research entries; eligible entries are the set of non-internal ones plus source unlocks
            Set<Holder<ResearchEntry>> playerEntries = Services.CAPABILITIES.knowledge(player).map(knowledge -> knowledge.getResearchSet().stream()
                            .map(abstractResearchKey -> abstractResearchKey instanceof ResearchEntryKey key ? key : null)
                            .filter(Objects::nonNull)
                            .map(key -> player.registryAccess().lookupOrThrow(RegistryKeysPM.RESEARCH_ENTRIES).get(key.getRootKey()).orElse(null))
                            .filter(Objects::nonNull)
                            .filter(holder -> holder.is(ResearchEntryTagsPM.SOURCE_UNLOCK) || !holder.value().flags().internal())
                            .map(holder -> (Holder<ResearchEntry>)holder)
                            .collect(Collectors.toSet()))
                    .orElseGet(HashSet::new);
            int unionSize = Sets.union(boardEntries, playerEntries).size();
            int differenceSize = Sets.difference(boardEntries, playerEntries).size();

            state.boardEntryCount = boardSize;
            state.contributableCount = unionSize - boardSize;
            state.unlearnedCount = differenceSize;
        }

        state.hasUnlearned = Services.CAPABILITIES.knowledge(player).map(knowledge -> {
            Set<AbstractResearchKey<?>> boardEntries = entity.getWhiteboardData().entries().stream()
                    .map(holder -> holder.unwrapKey().orElse(null))
                    .filter(Objects::nonNull)
                    .map(ResearchEntryKey::new)
                    .collect(Collectors.toSet());
            Set<AbstractResearchKey<?>> playerEntries = knowledge.getResearchSet();
            boardEntries.removeAll(playerEntries);
            return !boardEntries.isEmpty();
        }).orElse(false);

        int width = WhiteboardEntity.WIDTH;
        int height = WhiteboardEntity.HEIGHT;
        if (state.lightCoordsPerBlock.length != width * height) {
            state.lightCoordsPerBlock = new int[width * height];
        }

        float offsetX = (float)(-width) / 2.0F;
        float offsetY = (float)(-height) / 2.0F;
        Level level = entity.level();

        for (int segmentY = 0; segmentY < height; ++segmentY) {
            for (int segmentX = 0; segmentX < width; ++segmentX) {
                float segmentOffsetX = (float)segmentX + offsetX + 0.5F;
                float segmentOffsetY = (float)segmentY + offsetY + 0.5F;
                int x = entity.getBlockX();
                int y = Mth.floor(entity.getY() + (double)segmentOffsetY);
                int z = entity.getBlockZ();
                switch (direction) {
                    case NORTH -> x = Mth.floor(entity.getX() + (double)segmentOffsetX);
                    case WEST -> z = Mth.floor(entity.getZ() - (double)segmentOffsetX);
                    case SOUTH -> x = Mth.floor(entity.getX() - (double)segmentOffsetX);
                    case EAST -> z = Mth.floor(entity.getZ() + (double)segmentOffsetX);
                }

                state.lightCoordsPerBlock[segmentX + segmentY * width] = LevelRenderer.getLightCoords(level, new BlockPos(x, y, z));
            }
        }
    }

    private void renderWhiteboard(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, RenderType renderType, int[] lightCoordsMap, int width, int height, TextureAtlasSprite front, TextureAtlasSprite back) {
        submitNodeCollector.submitCustomGeometry(poseStack, renderType, (pose, buffer) -> {
            float offsetX = (float)(-width) / 2.0F;
            float offsetY = (float)(-height) / 2.0F;
            float edgeHalfWidth = 0.03125F;
            float backU0 = back.getU0();
            float backU1 = back.getU1();
            float backV0 = back.getV0();
            float backV1 = back.getV1();
            float topBottomU0 = back.getU0();
            float topBottomU1 = back.getU1();
            float topBottomV0 = back.getV0();
            float topBottomV1 = back.getV(0.0625F);
            float leftRightU0 = back.getU0();
            float leftRightU1 = back.getU(0.0625F);
            float leftRightV0 = back.getV0();
            float leftRightV1 = back.getV1();
            double deltaU = (double)1.0F / (double)width;
            double deltaV = (double)1.0F / (double)height;

            for(int segmentX = 0; segmentX < width; ++segmentX) {
                for(int segmentY = 0; segmentY < height; ++segmentY) {
                    float x0 = offsetX + (float)(segmentX + 1);
                    float x1 = offsetX + (float)segmentX;
                    float y0 = offsetY + (float)(segmentY + 1);
                    float y1 = offsetY + (float)segmentY;
                    int lightCoords = lightCoordsMap[segmentX + segmentY * width];
                    float frontU0 = front.getU((float)(deltaU * (double)(width - segmentX)));
                    float frontU1 = front.getU((float)(deltaU * (double)(width - (segmentX + 1))));
                    float frontV0 = front.getV((float)(deltaV * (double)(height - segmentY)));
                    float frontV1 = front.getV((float)(deltaV * (double)(height - (segmentY + 1))));
                    vertex(pose, buffer, x0, y1, frontU1, frontV0, -edgeHalfWidth, 0, 0, -1, lightCoords);
                    vertex(pose, buffer, x1, y1, frontU0, frontV0, -edgeHalfWidth, 0, 0, -1, lightCoords);
                    vertex(pose, buffer, x1, y0, frontU0, frontV1, -edgeHalfWidth, 0, 0, -1, lightCoords);
                    vertex(pose, buffer, x0, y0, frontU1, frontV1, -edgeHalfWidth, 0, 0, -1, lightCoords);
                    vertex(pose, buffer, x0, y0, backU1, backV0, edgeHalfWidth, 0, 0, 1, lightCoords);
                    vertex(pose, buffer, x1, y0, backU0, backV0, edgeHalfWidth, 0, 0, 1, lightCoords);
                    vertex(pose, buffer, x1, y1, backU0, backV1, edgeHalfWidth, 0, 0, 1, lightCoords);
                    vertex(pose, buffer, x0, y1, backU1, backV1, edgeHalfWidth, 0, 0, 1, lightCoords);
                    if (segmentY == height - 1) {
                        vertex(pose, buffer, x0, y0, topBottomU0, topBottomV0, -edgeHalfWidth, 0, 1, 0, lightCoords);
                        vertex(pose, buffer, x1, y0, topBottomU1, topBottomV0, -edgeHalfWidth, 0, 1, 0, lightCoords);
                        vertex(pose, buffer, x1, y0, topBottomU1, topBottomV1, edgeHalfWidth, 0, 1, 0, lightCoords);
                        vertex(pose, buffer, x0, y0, topBottomU0, topBottomV1, edgeHalfWidth, 0, 1, 0, lightCoords);
                    }

                    if (segmentY == 0) {
                        vertex(pose, buffer, x0, y1, topBottomU0, topBottomV0, edgeHalfWidth, 0, -1, 0, lightCoords);
                        vertex(pose, buffer, x1, y1, topBottomU1, topBottomV0, edgeHalfWidth, 0, -1, 0, lightCoords);
                        vertex(pose, buffer, x1, y1, topBottomU1, topBottomV1, -edgeHalfWidth, 0, -1, 0, lightCoords);
                        vertex(pose, buffer, x0, y1, topBottomU0, topBottomV1, -edgeHalfWidth, 0, -1, 0, lightCoords);
                    }

                    if (segmentX == width - 1) {
                        vertex(pose, buffer, x0, y0, leftRightU1, leftRightV0, edgeHalfWidth, -1, 0, 0, lightCoords);
                        vertex(pose, buffer, x0, y1, leftRightU1, leftRightV1, edgeHalfWidth, -1, 0, 0, lightCoords);
                        vertex(pose, buffer, x0, y1, leftRightU0, leftRightV1, -edgeHalfWidth, -1, 0, 0, lightCoords);
                        vertex(pose, buffer, x0, y0, leftRightU0, leftRightV0, -edgeHalfWidth, -1, 0, 0, lightCoords);
                    }

                    if (segmentX == 0) {
                        vertex(pose, buffer, x1, y0, leftRightU1, leftRightV0, -edgeHalfWidth, 1, 0, 0, lightCoords);
                        vertex(pose, buffer, x1, y1, leftRightU1, leftRightV1, -edgeHalfWidth, 1, 0, 0, lightCoords);
                        vertex(pose, buffer, x1, y1, leftRightU0, leftRightV1, edgeHalfWidth, 1, 0, 0, lightCoords);
                        vertex(pose, buffer, x1, y0, leftRightU0, leftRightV0, edgeHalfWidth, 1, 0, 0, lightCoords);
                    }
                }
            }

        });
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer buffer, float x, float y, float u, float v, float z, int nx, int ny, int nz, int lightCoords) {
        buffer.addVertex(pose, x, y, z).setColor(-1).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY).setLight(lightCoords).setNormal(pose, (float)nx, (float)ny, (float)nz);
    }

    private List<Component> getTooltipLines(@NotNull WhiteboardRenderState state) {
        List<Component> retVal = new ArrayList<>();
        if (state.boardEntryCount <= 0) {
            retVal.add(Component.translatable("tooltip.primalmagick.whiteboard.entry_count.empty"));
        } else if (state.boardEntryCount == 1) {
            retVal.add(Component.translatable("tooltip.primalmagick.whiteboard.entry_count.single"));
        } else {
            retVal.add(Component.translatable("tooltip.primalmagick.whiteboard.entry_count.multiple", state.boardEntryCount));
        }
        if (state.unlearnedCount > 0) {
            retVal.add(Component.translatable("tooltip.primalmagick.whiteboard.interact.learn", state.unlearnedCount).withStyle(ChatFormatting.GREEN, ChatFormatting.ITALIC));
        }
        if (state.contributableCount > 0) {
            retVal.add(Component.translatable("tooltip.primalmagick.whiteboard.interact.contribute", state.contributableCount).withStyle(ChatFormatting.GREEN, ChatFormatting.ITALIC));
        }
        if (state.boardEntryCount > 0) {
            retVal.add(Component.translatable("tooltip.primalmagick.whiteboard.interact.erase").withStyle(ChatFormatting.RED, ChatFormatting.ITALIC));
        }
        return retVal;
    }

    private void renderTooltip(@NotNull WhiteboardRenderState state, @NotNull PoseStack poseStack, @NotNull SubmitNodeCollector submitNodeCollector, @NotNull List<Component> lines) {
        Minecraft mc = Minecraft.getInstance();
        List<FormattedCharSequence> fittedLines = new ArrayList<>();
        lines.stream().map(line -> Tooltip.splitTooltip(mc, line)).forEach(fittedLines::addAll);
        float textWidth = fittedLines.stream().mapToInt(mc.font::width).max().orElse(0);
        float textHeight = fittedLines.size() * mc.font.lineHeight;
        float scale = 0.015F;
        double startX = (-textWidth / 2D) * scale;
        double startY = (textHeight / 2D) * scale;
        float shiftY = 0F;

        poseStack.pushPose();
        poseStack.translate(startX, startY, -0.5D);
        poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
        poseStack.scale(scale, scale, -scale);
        for (FormattedCharSequence line : fittedLines) {
            submitNodeCollector.submitText(poseStack, -textWidth, shiftY, line, true, Font.DisplayMode.NORMAL, 15728880, -1, 0, 0);
            shiftY += mc.font.lineHeight + 1;
        }
        poseStack.popPose();
    }
}
