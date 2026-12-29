.class public final Lfa0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LYE1;


# direct methods
.method public synthetic constructor <init>(LYE1;I)V
    .locals 0

    iput p2, p0, Lfa0;->a:I

    iput-object p1, p0, Lfa0;->b:LYE1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 2

    iget p2, p0, Lfa0;->a:I

    packed-switch p2, :pswitch_data_0

    iget-object p2, p0, Lfa0;->b:LYE1;

    iget-object v0, p2, LYE1;->a:Ljava/lang/Object;

    sget-object v1, LY51;->g:LpV;

    if-ne v0, v1, :cond_0

    iput-object p1, p2, LYE1;->a:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Flow has more than one element"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    iget-object p2, p0, Lfa0;->b:LYE1;

    iput-object p1, p2, LYE1;->a:Ljava/lang/Object;

    new-instance p1, Lkotlinx/coroutines/flow/internal/AbortFlowException;

    invoke-direct {p1, p0}, Lkotlinx/coroutines/flow/internal/AbortFlowException;-><init>(Ljava/lang/Object;)V

    throw p1

    :pswitch_1
    iget-object p2, p0, Lfa0;->b:LYE1;

    iput-object p1, p2, LYE1;->a:Ljava/lang/Object;

    new-instance p1, Lkotlinx/coroutines/flow/internal/AbortFlowException;

    invoke-direct {p1, p0}, Lkotlinx/coroutines/flow/internal/AbortFlowException;-><init>(Ljava/lang/Object;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
