.class public final synthetic LYM1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:LTp;

.field public final synthetic b:LaN1;


# direct methods
.method public synthetic constructor <init>(LTp;LaN1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYM1;->a:LTp;

    iput-object p2, p0, LYM1;->b:LaN1;

    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    iget-object p1, p0, LYM1;->b:LaN1;

    invoke-virtual {p1}, LRM1;->getScreen()LDM1;

    move-result-object p1

    iget-object p2, p0, LYM1;->a:LTp;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p3, "screen"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p3, 0x1

    iput-boolean p3, p2, LTp;->b:Z

    invoke-virtual {p2, p1}, LTp;->a(LDM1;)V

    return-void
.end method
