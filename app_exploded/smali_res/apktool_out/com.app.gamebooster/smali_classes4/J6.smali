.class public final LJ6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:LN6;

.field public final synthetic b:LK6;


# direct methods
.method public constructor <init>(LK6;LN6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ6;->b:LK6;

    iput-object p2, p0, LJ6;->a:LN6;

    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    iget-object p1, p0, LJ6;->b:LK6;

    iget-object p2, p1, LK6;->p:Landroid/content/DialogInterface$OnClickListener;

    iget-object p4, p0, LJ6;->a:LN6;

    iget-object p5, p4, LN6;->b:LP6;

    invoke-interface {p2, p5, p3}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    iget-boolean p1, p1, LK6;->r:Z

    if-nez p1, :cond_0

    iget-object p1, p4, LN6;->b:LP6;

    invoke-virtual {p1}, LP6;->dismiss()V

    :cond_0
    return-void
.end method
