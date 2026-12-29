.class public final LQq;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:[LCK1;

.field public c:Lcom/facebook/react/bridge/ReadableArray;

.field public final d:Z

.field public e:Z

.field public f:Landroid/graphics/Matrix;

.field public g:Landroid/graphics/Rect;

.field public h:Lcom/horcrux/svg/n;


# direct methods
.method public constructor <init>(I[LCK1;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LQq;->a:I

    iput-object p2, p0, LQq;->b:[LCK1;

    const/4 p1, 0x1

    if-ne p3, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, LQq;->d:Z

    return-void
.end method


# virtual methods
.method public final a(LCK1;DFF)D
    .locals 9

    iget-boolean v0, p0, LQq;->d:Z

    if-eqz v0, :cond_0

    iget-object v0, p1, LCK1;->b:Lcom/horcrux/svg/SVGLength$UnitType;

    sget-object v1, Lcom/horcrux/svg/SVGLength$UnitType;->NUMBER:Lcom/horcrux/svg/SVGLength$UnitType;

    if-ne v0, v1, :cond_0

    move-wide v5, p2

    goto :goto_0

    :cond_0
    float-to-double v0, p4

    move-wide v5, v0

    :goto_0
    float-to-double v7, p5

    move-object v2, p1

    move-wide v3, p2

    invoke-static/range {v2 .. v8}, LeM;->F(LCK1;DDD)D

    move-result-wide p1

    return-wide p1
.end method
