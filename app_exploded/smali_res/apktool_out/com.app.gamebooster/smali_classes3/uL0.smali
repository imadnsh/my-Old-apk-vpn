.class public final LuL0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lyn;


# instance fields
.field public final synthetic a:LvL0;

.field public final synthetic b:LYE1;

.field public final synthetic c:I


# direct methods
.method public constructor <init>(LvL0;LYE1;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LuL0;->a:LvL0;

    iput-object p2, p0, LuL0;->b:LYE1;

    iput p3, p0, LuL0;->c:I

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 3

    iget-object v0, p0, LuL0;->b:LYE1;

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LrL0;

    iget v1, p0, LuL0;->c:I

    iget-object v2, p0, LuL0;->a:LvL0;

    invoke-virtual {v2, v0, v1}, LvL0;->r0(LrL0;I)Z

    move-result v0

    return v0
.end method
