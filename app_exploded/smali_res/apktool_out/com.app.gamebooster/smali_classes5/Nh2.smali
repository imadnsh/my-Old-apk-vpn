.class public final LNh2;
.super Ldi2;
.source "SourceFile"


# instance fields
.field public final b:I

.field public final c:Z

.field public final d:Z

.field public final synthetic e:Lei2;


# direct methods
.method public constructor <init>(Lei2;IIZZ)V
    .locals 0

    iput-object p1, p0, LNh2;->e:Lei2;

    invoke-direct {p0, p2}, Ldi2;-><init>(I)V

    iput p3, p0, LNh2;->b:I

    iput-boolean p4, p0, LNh2;->d:Z

    iput-boolean p5, p0, LNh2;->c:Z

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 4

    iget-boolean v0, p0, LNh2;->d:Z

    iget-object v1, p0, LNh2;->e:Lei2;

    if-nez v0, :cond_0

    iget-object v0, v1, Lei2;->b:LN61;

    iget v1, p0, LNh2;->b:I

    iget-boolean v2, p0, LNh2;->c:Z

    iget v3, p0, Ldi2;->a:I

    invoke-virtual {v0, v3, v1, v2}, LN61;->setJSResponder(IIZ)V

    return-void

    :cond_0
    iget-object v0, v1, Lei2;->b:LN61;

    invoke-virtual {v0}, LN61;->clearJSResponder()V

    return-void
.end method
