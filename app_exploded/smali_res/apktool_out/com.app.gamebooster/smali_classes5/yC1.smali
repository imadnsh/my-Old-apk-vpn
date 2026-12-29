.class public final synthetic LyC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# instance fields
.field public final synthetic a:Lsz1;

.field public final synthetic b:LS92;


# direct methods
.method public synthetic constructor <init>(LS92;Lsz1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LyC1;->a:Lsz1;

    iput-object p1, p0, LyC1;->b:LS92;

    return-void
.end method


# virtual methods
.method public final onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 2

    iget-object v0, p0, LyC1;->a:Lsz1;

    iget-object v1, p0, LyC1;->b:LS92;

    invoke-static {v0, v1, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->b(Lsz1;LS92;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method
