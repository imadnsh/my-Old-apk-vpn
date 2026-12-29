.class public final LcC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LvG1;


# instance fields
.field public final a:LdC;


# direct methods
.method public constructor <init>(LdC;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LcC;->a:LdC;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, LcC;->a:LdC;

    invoke-virtual {v0}, LdC;->w()V

    return-void
.end method

.method public final f()V
    .locals 1

    iget-object v0, p0, LcC;->a:LdC;

    invoke-virtual {v0}, LdC;->w()V

    return-void
.end method
