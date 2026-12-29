.class public final LA40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LB40;


# direct methods
.method public synthetic constructor <init>(LB40;I)V
    .locals 0

    iput p2, p0, LA40;->a:I

    iput-object p1, p0, LA40;->b:LB40;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LA40;->a:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, LB40;->e:Ljava/util/LinkedHashSet;

    iget-object v1, p0, LA40;->b:LB40;

    iget-object v1, v1, LB40;->c:LH;

    invoke-static {v0}, LCg2;->k(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0, v1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    iget-object v1, p0, LA40;->b:LB40;

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    new-instance v2, LH;

    const/16 v3, 0xd

    invoke-direct {v2, v0, v3}, LH;-><init>(Ljava/lang/Object;I)V

    sget-object v0, LB40;->e:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iput-object v2, v1, LB40;->c:LH;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
