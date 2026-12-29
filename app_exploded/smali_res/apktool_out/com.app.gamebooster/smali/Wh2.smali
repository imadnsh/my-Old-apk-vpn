.class public final LWh2;
.super Ldi2;
.source "SourceFile"


# instance fields
.field public final synthetic b:Lei2;


# direct methods
.method public constructor <init>(Lei2;I)V
    .locals 0

    iput-object p1, p0, LWh2;->b:Lei2;

    invoke-direct {p0, p2}, Ldi2;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 2

    iget-object v0, p0, LWh2;->b:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget v1, p0, Ldi2;->a:I

    invoke-virtual {v0, v1}, LN61;->removeRootView(I)V

    return-void
.end method
