.class public final LdS;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:Lte0;


# direct methods
.method public synthetic constructor <init>(Lte0;I)V
    .locals 0

    iput p2, p0, LdS;->a:I

    iput-object p1, p0, LdS;->b:Lte0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LdS;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LdS;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LaZ0;

    instance-of v1, v0, LDM0;

    if-eqz v1, :cond_0

    check-cast v0, LDM0;

    invoke-virtual {v0}, LDM0;->h()LaZ0;

    move-result-object v0

    :cond_0
    return-object v0

    :pswitch_0
    iget-object v0, p0, LdS;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
