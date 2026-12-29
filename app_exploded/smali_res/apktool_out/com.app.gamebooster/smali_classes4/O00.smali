.class public final LO00;
.super LQ92;
.source "SourceFile"


# instance fields
.field public final synthetic a:LQ00;


# direct methods
.method public constructor <init>(LQ00;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO00;->a:LQ00;

    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    iget-object p1, p0, LO00;->a:LQ00;

    invoke-virtual {p1}, LQ00;->b()LR00;

    move-result-object p1

    invoke-virtual {p1}, LR00;->a()V

    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    iget-object p1, p0, LO00;->a:LQ00;

    invoke-virtual {p1}, LQ00;->b()LR00;

    move-result-object p1

    invoke-virtual {p1}, LR00;->b()V

    return-void
.end method
