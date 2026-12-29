.class public final synthetic Le61;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;III)V
    .locals 0

    iput p4, p0, Le61;->a:I

    iput-object p1, p0, Le61;->b:Landroid/view/View;

    iput p2, p0, Le61;->c:I

    iput p3, p0, Le61;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Le61;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Le61;->c:I

    iget v1, p0, Le61;->d:I

    iget-object v2, p0, Le61;->b:Landroid/view/View;

    invoke-static {v2, v0, v1}, Lcom/swmansion/reanimated/NativeMethodsHelper;->b(Landroid/view/View;II)V

    return-void

    :pswitch_0
    iget v0, p0, Le61;->c:I

    iget v1, p0, Le61;->d:I

    iget-object v2, p0, Le61;->b:Landroid/view/View;

    invoke-static {v2, v0, v1}, Lcom/swmansion/reanimated/NativeMethodsHelper;->a(Landroid/view/View;II)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
