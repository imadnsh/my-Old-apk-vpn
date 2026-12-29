.class public final LYh2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lai2;


# instance fields
.field public final a:Z

.field public final synthetic b:Lei2;


# direct methods
.method public constructor <init>(Lei2;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYh2;->b:Lei2;

    iput-boolean p2, p0, LYh2;->a:Z

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 2

    iget-object v0, p0, LYh2;->b:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget-boolean v1, p0, LYh2;->a:Z

    invoke-virtual {v0, v1}, LN61;->setLayoutAnimationEnabled(Z)V

    return-void
.end method
