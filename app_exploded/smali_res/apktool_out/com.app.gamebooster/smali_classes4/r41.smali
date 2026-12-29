.class public abstract Lr41;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LcG1;

.field public static final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LcG1;

    const-string v1, "[^\\p{L}\\p{Digit}]"

    invoke-direct {v0, v1}, LcG1;-><init>(Ljava/lang/String;)V

    sput-object v0, Lr41;->a:LcG1;

    const-string v0, "$context_receiver"

    sput-object v0, Lr41;->b:Ljava/lang/String;

    return-void
.end method
