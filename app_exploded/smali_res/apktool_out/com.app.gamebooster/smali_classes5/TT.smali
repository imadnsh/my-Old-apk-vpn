.class public final LTT;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LuB1;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    iput p1, p0, LTT;->a:I

    packed-switch p1, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    .line 1
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object p1, LOp1;->c:LOp1;

    iput-object p1, p0, LTT;->b:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(LQT;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LTT;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LTT;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final getPointerEvents()LOp1;
    .locals 1

    iget v0, p0, LTT;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LTT;->b:Ljava/lang/Object;

    check-cast v0, LOp1;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LTT;->b:Ljava/lang/Object;

    check-cast v0, LTT;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LTT;->getPointerEvents()LOp1;

    move-result-object v0

    goto :goto_0

    :cond_0
    sget-object v0, LOp1;->b:LOp1;

    :goto_0
    return-object v0

    :pswitch_1
    iget-object v0, p0, LTT;->b:Ljava/lang/Object;

    check-cast v0, LQT;

    invoke-virtual {v0}, LQT;->getBlockGestures$react_native_screens_release()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, LOp1;->e:LOp1;

    goto :goto_1

    :cond_1
    sget-object v0, LOp1;->b:LOp1;

    :goto_1
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
