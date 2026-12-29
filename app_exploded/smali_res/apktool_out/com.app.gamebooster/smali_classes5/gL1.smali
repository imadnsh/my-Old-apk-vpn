.class public final LgL1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF50;


# instance fields
.field public final a:Ljava/security/MessageDigest;

.field public final b:Ls02;


# direct methods
.method public constructor <init>(Ljava/security/MessageDigest;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ls02;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LgL1;->b:Ls02;

    iput-object p1, p0, LgL1;->a:Ljava/security/MessageDigest;

    return-void
.end method


# virtual methods
.method public final b()Ls02;
    .locals 1

    iget-object v0, p0, LgL1;->b:Ls02;

    return-object v0
.end method
