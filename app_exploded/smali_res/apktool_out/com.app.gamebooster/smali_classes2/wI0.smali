.class public final LwI0;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:Lig2;

.field public final c:Ljava/util/List;


# direct methods
.method public constructor <init>(LaZ0;Ldg2;Lig2;Ljava/util/List;Z)V
    .locals 0

    const/4 p1, 0x1

    iput p1, p0, LwI0;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LwI0;->b:Lig2;

    iput-object p4, p0, LwI0;->c:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ldg2;Lig2;Ljava/util/List;Z)V
    .locals 0

    const/4 p1, 0x0

    iput p1, p0, LwI0;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LwI0;->b:Lig2;

    iput-object p3, p0, LwI0;->c:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LwI0;->a:I

    check-cast p1, LzI0;

    packed-switch v0, :pswitch_data_0

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LwI0;->b:Lig2;

    invoke-interface {p1}, Lig2;->c()Lzx;

    :goto_0
    const/4 p1, 0x0

    return-object p1

    :pswitch_0
    const-string v0, "refiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LwI0;->b:Lig2;

    invoke-interface {p1}, Lig2;->c()Lzx;

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
