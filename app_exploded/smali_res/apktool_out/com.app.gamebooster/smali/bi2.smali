.class public final Lbi2;
.super Ldi2;
.source "SourceFile"


# instance fields
.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:LZv2;

.field public final synthetic h:Lei2;


# direct methods
.method public constructor <init>(Lei2;IIIIIILZv2;)V
    .locals 0

    iput-object p1, p0, Lbi2;->h:Lei2;

    invoke-direct {p0, p3}, Ldi2;-><init>(I)V

    iput p2, p0, Lbi2;->b:I

    iput p4, p0, Lbi2;->c:I

    iput p5, p0, Lbi2;->d:I

    iput p6, p0, Lbi2;->e:I

    iput p7, p0, Lbi2;->f:I

    iput-object p8, p0, Lbi2;->g:LZv2;

    const-string p1, "updateLayout"

    invoke-static {p1, p3}, Lth0;->g(Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 9

    const-string v0, "updateLayout"

    iget v1, p0, Ldi2;->a:I

    invoke-static {v0, v1}, Lth0;->r(Ljava/lang/String;I)V

    iget-object v0, p0, Lbi2;->h:Lei2;

    iget-object v1, v0, Lei2;->b:LN61;

    iget v7, p0, Lbi2;->f:I

    iget-object v8, p0, Lbi2;->g:LZv2;

    iget v2, p0, Lbi2;->b:I

    iget v3, p0, Ldi2;->a:I

    iget v4, p0, Lbi2;->c:I

    iget v5, p0, Lbi2;->d:I

    iget v6, p0, Lbi2;->e:I

    invoke-virtual/range {v1 .. v8}, LN61;->updateLayout(IIIIIILZv2;)V

    return-void
.end method
