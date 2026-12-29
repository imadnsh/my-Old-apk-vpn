.class public final synthetic LZa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lh11;

.field public final synthetic c:LwB;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lh11;LwB;II)V
    .locals 0

    iput p4, p0, LZa;->a:I

    iput-object p1, p0, LZa;->b:Lh11;

    iput-object p2, p0, LZa;->c:LwB;

    iput p3, p0, LZa;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LZa;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    iget p2, p0, LZa;->d:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LZa;->b:Lh11;

    iget-object v1, p0, LZa;->c:LwB;

    invoke-static {v0, v1, p1, p2}, Laz0;->b(Lh11;LwB;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget p2, p0, LZa;->d:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LZa;->b:Lh11;

    iget-object v1, p0, LZa;->c:LwB;

    invoke-static {v0, v1, p1, p2}, Laz0;->c(Lh11;LwB;LXB;I)V

    goto :goto_0

    :pswitch_1
    iget p2, p0, LZa;->d:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LZa;->b:Lh11;

    iget-object v1, p0, LZa;->c:LwB;

    invoke-static {v0, v1, p1, p2}, LWP;->d(Lh11;LwB;LXB;I)V

    goto :goto_0

    :pswitch_2
    iget p2, p0, LZa;->d:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LZa;->b:Lh11;

    iget-object v1, p0, LZa;->c:LwB;

    invoke-static {v0, v1, p1, p2}, Lbv2;->d(Lh11;LwB;LXB;I)V

    goto :goto_0

    :pswitch_3
    iget p2, p0, LZa;->d:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LZa;->b:Lh11;

    iget-object v1, p0, LZa;->c:LwB;

    invoke-static {v0, v1, p1, p2}, Lbv2;->c(Lh11;LwB;LXB;I)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
