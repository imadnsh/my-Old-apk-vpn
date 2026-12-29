.class public final Lix2;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:Landroid/webkit/WebView;


# direct methods
.method public constructor <init>(LAx2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lix2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iget-object p1, p1, LAx2;->g:Landroid/webkit/WebView;

    .line 4
    iput-object p1, p0, Lix2;->b:Landroid/webkit/WebView;

    return-void
.end method

.method public constructor <init>(Lkx2;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lix2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    iget-object p1, p1, Lkx2;->g:Landroid/webkit/WebView;

    .line 2
    iput-object p1, p0, Lix2;->b:Landroid/webkit/WebView;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, Lix2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lix2;->b:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    return-void

    :pswitch_0
    iget-object v0, p0, Lix2;->b:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
