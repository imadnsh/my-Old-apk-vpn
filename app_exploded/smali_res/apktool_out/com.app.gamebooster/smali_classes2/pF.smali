.class public abstract LpF;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:LCn;

.field public static final g:I

.field public static final h:F

.field public static final i:F

.field public static final j:F

.field public static final k:F

.field public static final l:F

.field public static final m:J

.field public static final n:Loc0;

.field public static final o:J

.field public static final p:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x70

    int-to-float v0, v0

    sput v0, LpF;->a:F

    const/16 v0, 0x118

    int-to-float v0, v0

    sput v0, LpF;->b:F

    const/16 v0, 0x30

    int-to-float v0, v0

    sput v0, LpF;->c:F

    const/4 v0, 0x3

    int-to-float v0, v0

    sput v0, LpF;->d:F

    const/4 v0, 0x4

    int-to-float v0, v0

    sput v0, LpF;->e:F

    sget-object v0, LyV0;->l:LCn;

    sput-object v0, LpF;->f:LCn;

    const/4 v0, 0x5

    sput v0, LpF;->g:I

    const/16 v0, 0xc

    int-to-float v0, v0

    sput v0, LpF;->h:F

    const/16 v0, 0x8

    int-to-float v0, v0

    sput v0, LpF;->i:F

    const/16 v1, 0x18

    int-to-float v1, v1

    sput v1, LpF;->j:F

    const/4 v1, 0x1

    int-to-float v1, v1

    sput v1, LpF;->k:F

    sput v0, LpF;->l:F

    const/16 v0, 0xe

    invoke-static {v0}, LyB2;->E(I)J

    move-result-wide v0

    sput-wide v0, LpF;->m:J

    sget-object v0, Loc0;->f:Loc0;

    sput-object v0, LpF;->n:Loc0;

    const/16 v0, 0x14

    invoke-static {v0}, LyB2;->E(I)J

    move-result-wide v0

    sput-wide v0, LpF;->o:J

    const v0, 0x3dcccccd    # 0.1f

    const-wide v1, 0x100000000L

    invoke-static {v0, v1, v2}, LyB2;->Q(FJ)J

    move-result-wide v0

    sput-wide v0, LpF;->p:J

    return-void
.end method
