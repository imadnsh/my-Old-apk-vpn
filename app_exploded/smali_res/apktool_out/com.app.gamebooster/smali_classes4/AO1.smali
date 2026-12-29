.class public final LAO1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# instance fields
.field public final synthetic a:LwI;


# direct methods
.method public constructor <init>(LwI;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAO1;->a:LwI;

    return-void
.end method


# virtual methods
.method public final onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    iget-object p1, p0, LAO1;->a:LwI;

    invoke-virtual {p1}, LHO1;->q()V

    const/4 p1, 0x1

    return p1
.end method
