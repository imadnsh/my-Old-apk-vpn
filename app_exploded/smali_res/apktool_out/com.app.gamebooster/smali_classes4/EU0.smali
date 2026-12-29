.class public final synthetic LEU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHU0;


# instance fields
.field public final synthetic a:LIU0;

.field public final synthetic b:LXF0;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:LHw0;


# direct methods
.method public synthetic constructor <init>(LIU0;LXF0;Ljava/lang/Object;LHw0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LEU0;->a:LIU0;

    iput-object p2, p0, LEU0;->b:LXF0;

    iput-object p3, p0, LEU0;->c:Ljava/lang/Object;

    iput-object p4, p0, LEU0;->d:LHw0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, LEU0;->c:Ljava/lang/Object;

    iget-object v1, p0, LEU0;->d:LHw0;

    iget-object v2, p0, LEU0;->a:LIU0;

    iget-object v3, p0, LEU0;->b:LXF0;

    invoke-virtual {v2, v3, v0, v1}, LIU0;->a(LXF0;Ljava/lang/Object;LHw0;)V

    return-void
.end method
