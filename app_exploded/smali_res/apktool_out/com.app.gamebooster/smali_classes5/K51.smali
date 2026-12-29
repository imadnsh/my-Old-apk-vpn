.class public final synthetic LK51;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;I)V
    .locals 0

    iput p2, p0, LK51;->a:I

    iput-object p1, p0, LK51;->b:Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LK51;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LK51;->b:Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;->e(Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;)Lcf1;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LK51;->b:Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;->b(Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;)LM7;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
