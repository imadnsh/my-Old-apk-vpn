.class public final synthetic LCA;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lq82;

.field public final synthetic c:LwB;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lq82;LwB;II)V
    .locals 0

    iput p4, p0, LCA;->a:I

    iput-object p1, p0, LCA;->b:Lq82;

    iput-object p2, p0, LCA;->c:LwB;

    iput p3, p0, LCA;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LCA;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    iget p2, p0, LCA;->d:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LCA;->b:Lq82;

    iget-object v1, p0, LCA;->c:LwB;

    invoke-static {v0, v1, p1, p2}, LGa2;->a(Lq82;LwB;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget p2, p0, LCA;->d:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LCA;->b:Lq82;

    iget-object v1, p0, LCA;->c:LwB;

    invoke-static {v0, v1, p1, p2}, LZI;->a(Lq82;LwB;LXB;I)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
