.class public final LUl2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:LUl2;

.field public static final e:LUl2;

.field public static final f:LUl2;

.field public static final g:LUl2;

.field public static final h:LUl2;

.field public static final i:LUl2;

.field public static final j:LUl2;

.field public static final k:LUl2;

.field public static final l:LUl2;


# instance fields
.field public final a:D

.field public final b:D

.field public final c:D


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LUl2;

    const-wide/high16 v1, -0x4010000000000000L    # -1.0

    const-wide/16 v3, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LUl2;-><init>(DD)V

    sput-object v0, LUl2;->d:LUl2;

    new-instance v0, LUl2;

    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    invoke-direct {v0, v5, v6, v3, v4}, LUl2;-><init>(DD)V

    sput-object v0, LUl2;->e:LUl2;

    new-instance v0, LUl2;

    invoke-direct {v0, v3, v4, v1, v2}, LUl2;-><init>(DD)V

    sput-object v0, LUl2;->f:LUl2;

    new-instance v0, LUl2;

    invoke-direct {v0, v3, v4, v5, v6}, LUl2;-><init>(DD)V

    sput-object v0, LUl2;->g:LUl2;

    new-instance v0, LUl2;

    invoke-direct {v0, v5, v6, v1, v2}, LUl2;-><init>(DD)V

    sput-object v0, LUl2;->h:LUl2;

    new-instance v0, LUl2;

    invoke-direct {v0, v5, v6, v5, v6}, LUl2;-><init>(DD)V

    sput-object v0, LUl2;->i:LUl2;

    new-instance v0, LUl2;

    invoke-direct {v0, v1, v2, v1, v2}, LUl2;-><init>(DD)V

    sput-object v0, LUl2;->j:LUl2;

    new-instance v0, LUl2;

    invoke-direct {v0, v1, v2, v5, v6}, LUl2;-><init>(DD)V

    sput-object v0, LUl2;->k:LUl2;

    new-instance v0, LUl2;

    invoke-direct {v0, v3, v4, v3, v4}, LUl2;-><init>(DD)V

    sput-object v0, LUl2;->l:LUl2;

    return-void
.end method

.method public constructor <init>(DD)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1, p2, p3, p4}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v0

    iput-wide v0, p0, LUl2;->c:D

    const-wide v2, 0x3fb999999999999aL    # 0.1

    cmpl-double v2, v0, v2

    if-lez v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-wide/16 v3, 0x0

    if-eqz v2, :cond_1

    div-double/2addr p1, v0

    goto :goto_1

    :cond_1
    move-wide p1, v3

    :goto_1
    iput-wide p1, p0, LUl2;->a:D

    if-eqz v2, :cond_2

    div-double v3, p3, v0

    :cond_2
    iput-wide v3, p0, LUl2;->b:D

    return-void
.end method
