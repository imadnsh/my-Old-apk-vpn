.class public final synthetic LqG0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroid/widget/EditText;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LqG0;->a:Landroid/widget/EditText;

    iput-boolean p2, p0, LqG0;->b:Z

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lxt2;

    const-string v0, "insetsController"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lxt2;->a(Z)V

    new-instance p1, Ln;

    const/4 v0, 0x4

    iget-boolean v1, p0, LqG0;->b:Z

    iget-object v2, p0, LqG0;->a:Landroid/widget/EditText;

    invoke-direct {p1, v1, v2, v0}, Ln;-><init>(ZLjava/lang/Object;I)V

    invoke-virtual {v2, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
