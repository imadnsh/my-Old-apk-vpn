.class public final synthetic LYm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lbn;

.field public final synthetic c:Lte0;


# direct methods
.method public synthetic constructor <init>(Lbn;Lte0;II)V
    .locals 0

    iput p4, p0, LYm;->a:I

    iput-object p1, p0, LYm;->b:Lbn;

    iput-object p2, p0, LYm;->c:Lte0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LYm;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    const/4 p2, 0x7

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LYm;->b:Lbn;

    iget-object v1, p0, LYm;->c:Lte0;

    invoke-virtual {v0, v1, p1, p2}, Lbn;->b(Lte0;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const/4 p2, 0x7

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LYm;->b:Lbn;

    iget-object v1, p0, LYm;->c:Lte0;

    invoke-virtual {v0, v1, p1, p2}, Lbn;->b(Lte0;LXB;I)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
