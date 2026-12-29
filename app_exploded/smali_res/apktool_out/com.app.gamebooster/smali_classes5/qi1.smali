.class public final synthetic Lqi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lte0;

.field public final synthetic c:Lte0;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Lzz;


# direct methods
.method public synthetic constructor <init>(FLte0;Lte0;Lkotlin/jvm/functions/Function2;Lzz;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lqi1;->a:F

    iput-object p2, p0, Lqi1;->b:Lte0;

    iput-object p3, p0, Lqi1;->c:Lte0;

    iput-object p4, p0, Lqi1;->d:Lkotlin/jvm/functions/Function2;

    iput-object p5, p0, Lqi1;->e:Lzz;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget v0, p0, Lqi1;->a:F

    iget-object v1, p0, Lqi1;->b:Lte0;

    iget-object v2, p0, Lqi1;->c:Lte0;

    iget-object v3, p0, Lqi1;->d:Lkotlin/jvm/functions/Function2;

    iget-object v4, p0, Lqi1;->e:Lzz;

    invoke-static/range {v0 .. v6}, LFB1;->H(FLte0;Lte0;Lkotlin/jvm/functions/Function2;Lzz;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
