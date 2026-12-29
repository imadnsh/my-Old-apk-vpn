.class public final synthetic LIa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lte0;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(JLte0;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LIa;->a:J

    iput-object p3, p0, LIa;->b:Lte0;

    iput-boolean p4, p0, LIa;->c:Z

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, LJs;

    iget-object v0, p1, LJs;->a:Lrr;

    invoke-interface {v0}, Lrr;->b()J

    move-result-wide v0

    const/16 v2, 0x20

    shr-long/2addr v0, v2

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    invoke-static {p1, v0}, LCg2;->I(LJs;F)LXq0;

    move-result-object v0

    new-instance v1, LPo;

    iget-wide v2, p0, LIa;->a:J

    const/4 v4, 0x5

    invoke-direct {v1, v2, v3, v4}, LPo;-><init>(JI)V

    new-instance v2, LJa;

    iget-object v3, p0, LIa;->b:Lte0;

    iget-boolean v4, p0, LIa;->c:Z

    invoke-direct {v2, v3, v4, v0, v1}, LJa;-><init>(Lte0;ZLXq0;LPo;)V

    invoke-virtual {p1, v2}, LJs;->a(Lkotlin/jvm/functions/Function1;)Lty2;

    move-result-object p1

    return-object p1
.end method
