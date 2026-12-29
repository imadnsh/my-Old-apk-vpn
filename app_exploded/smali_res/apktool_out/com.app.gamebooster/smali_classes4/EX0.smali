.class public abstract LEX0;
.super Lzw;
.source "SourceFile"


# instance fields
.field public final j:J


# direct methods
.method public constructor <init>(LOJ;LSJ;Landroidx/media3/common/Format;ILjava/lang/Object;JJJ)V
    .locals 11

    const/4 v3, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move v5, p4

    move-object/from16 v6, p5

    move-wide/from16 v7, p6

    move-wide/from16 v9, p8

    invoke-direct/range {v0 .. v10}, Lzw;-><init>(LOJ;LSJ;ILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    invoke-static {p3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-wide/from16 p1, p10

    iput-wide p1, p0, LEX0;->j:J

    return-void
.end method
