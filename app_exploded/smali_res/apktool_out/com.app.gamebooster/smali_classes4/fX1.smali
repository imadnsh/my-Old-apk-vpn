.class public final LfX1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lts1;


# direct methods
.method public synthetic constructor <init>(Lts1;I)V
    .locals 0

    iput p2, p0, LfX1;->a:I

    iput-object p1, p0, LfX1;->b:Lts1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 0

    iget p2, p0, LfX1;->a:I

    packed-switch p2, :pswitch_data_0

    iget-object p2, p0, LfX1;->b:Lts1;

    invoke-virtual {p2, p1}, Lts1;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object p2, p0, LfX1;->b:Lts1;

    invoke-virtual {p2, p1}, Lts1;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
