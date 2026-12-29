.class public final synthetic La3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, La3;->a:I

    iput-object p1, p0, La3;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onStateChanged(LXN0;LEN0;)V
    .locals 1

    iget p1, p0, La3;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, La3;->b:Ljava/lang/Object;

    check-cast p1, LGL1;

    sget-object v0, LEN0;->ON_START:LEN0;

    if-ne p2, v0, :cond_0

    const/4 p2, 0x1

    iput-boolean p2, p1, LGL1;->c:Z

    goto :goto_0

    :cond_0
    sget-object v0, LEN0;->ON_STOP:LEN0;

    if-ne p2, v0, :cond_1

    const/4 p2, 0x0

    iput-boolean p2, p1, LGL1;->c:Z

    :cond_1
    :goto_0
    return-void

    :pswitch_0
    iget-object p1, p0, La3;->b:Ljava/lang/Object;

    check-cast p1, Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
