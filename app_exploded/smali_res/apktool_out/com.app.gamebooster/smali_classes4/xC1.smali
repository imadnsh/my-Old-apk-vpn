.class public final synthetic LxC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic a:LS92;

.field public final synthetic b:Lsz1;


# direct methods
.method public synthetic constructor <init>(LS92;Lsz1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LxC1;->a:LS92;

    iput-object p2, p0, LxC1;->b:Lsz1;

    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 2

    iget-object v0, p0, LxC1;->a:LS92;

    iget-object v1, p0, LxC1;->b:Lsz1;

    invoke-static {v0, v1, p1, p2}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->a(LS92;Lsz1;Landroid/view/View;Z)V

    return-void
.end method
