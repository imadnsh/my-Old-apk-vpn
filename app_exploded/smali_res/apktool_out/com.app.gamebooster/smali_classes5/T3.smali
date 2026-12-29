.class public final LT3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw91;


# static fields
.field public static final a:LT3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LT3;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LT3;->a:LT3;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Active"

    return-object v0
.end method
