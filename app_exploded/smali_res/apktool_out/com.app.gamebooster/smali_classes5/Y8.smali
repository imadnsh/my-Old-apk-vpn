.class public final synthetic LY8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lh11;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lh11;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LY8;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LY8;->b:Lh11;

    iput p2, p0, LY8;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Lh11;II)V
    .locals 0

    .line 2
    const/4 p2, 0x0

    iput p2, p0, LY8;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LY8;->b:Lh11;

    iput p3, p0, LY8;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LY8;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    iget p2, p0, LY8;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LY8;->b:Lh11;

    invoke-static {v0, p1, p2}, Lbq;->a(Lh11;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LY8;->b:Lh11;

    iget v1, p0, LY8;->c:I

    invoke-static {v0, p1, p2, v1}, Lb9;->b(Lh11;LXB;II)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
