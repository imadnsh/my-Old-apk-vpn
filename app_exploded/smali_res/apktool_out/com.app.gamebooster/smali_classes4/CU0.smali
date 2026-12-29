.class public final synthetic LCU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHU0;


# instance fields
.field public final synthetic a:LIU0;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LIU0;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCU0;->a:LIU0;

    iput p2, p0, LCU0;->b:I

    iput p3, p0, LCU0;->c:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LCU0;->b:I

    iget v1, p0, LCU0;->c:I

    iget-object v2, p0, LCU0;->a:LIU0;

    invoke-virtual {v2, v0, v1}, LIU0;->s(II)V

    return-void
.end method
