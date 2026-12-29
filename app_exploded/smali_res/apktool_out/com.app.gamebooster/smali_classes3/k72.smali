.class public final synthetic Lk72;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LY81;

.field public final synthetic c:Landroid/graphics/drawable/Icon;


# direct methods
.method public synthetic constructor <init>(LY81;Landroid/graphics/drawable/Icon;II)V
    .locals 0

    iput p4, p0, Lk72;->a:I

    iput-object p1, p0, Lk72;->b:LY81;

    iput-object p2, p0, Lk72;->c:Landroid/graphics/drawable/Icon;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lk72;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    const/16 p2, 0x31

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, Lk72;->b:LY81;

    iget-object v1, p0, Lk72;->c:Landroid/graphics/drawable/Icon;

    invoke-virtual {v0, v1, p1, p2}, LY81;->e(Landroid/graphics/drawable/Icon;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const/16 p2, 0x31

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, Lk72;->b:LY81;

    iget-object v1, p0, Lk72;->c:Landroid/graphics/drawable/Icon;

    invoke-virtual {v0, v1, p1, p2}, LY81;->e(Landroid/graphics/drawable/Icon;LXB;I)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
