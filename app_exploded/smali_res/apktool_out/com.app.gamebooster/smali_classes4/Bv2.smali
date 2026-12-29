.class public final synthetic LBv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:LCv2;

.field public final synthetic b:I

.field public final synthetic c:Leo1;

.field public final synthetic d:I

.field public final synthetic e:LpX0;


# direct methods
.method public synthetic constructor <init>(LCv2;ILeo1;ILpX0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBv2;->a:LCv2;

    iput p2, p0, LBv2;->b:I

    iput-object p3, p0, LBv2;->c:Leo1;

    iput p4, p0, LBv2;->d:I

    iput-object p5, p0, LBv2;->e:LpX0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, Ldo1;

    iget-object v0, p0, LBv2;->a:LCv2;

    iget-object v0, v0, LCv2;->c:Lkotlin/jvm/functions/Function2;

    iget-object v1, p0, LBv2;->c:Leo1;

    iget v2, v1, Leo1;->a:I

    iget v3, p0, LBv2;->b:I

    sub-int/2addr v3, v2

    iget v2, v1, Leo1;->b:I

    iget v4, p0, LBv2;->d:I

    sub-int/2addr v4, v2

    int-to-long v2, v3

    const/16 v5, 0x20

    shl-long/2addr v2, v5

    int-to-long v4, v4

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    or-long/2addr v2, v4

    new-instance v4, LGx0;

    invoke-direct {v4, v2, v3}, LGx0;-><init>(J)V

    iget-object v2, p0, LBv2;->e:LpX0;

    invoke-interface {v2}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v2

    invoke-interface {v0, v4, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lyx0;

    iget-wide v2, v0, Lyx0;->a:J

    invoke-static {p1, v1, v2, v3}, Ldo1;->o(Ldo1;Leo1;J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
