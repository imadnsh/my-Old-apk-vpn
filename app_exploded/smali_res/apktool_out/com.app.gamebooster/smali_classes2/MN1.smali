.class public final LMN1;
.super Lg11;
.source "SourceFile"

# interfaces
.implements Lze2;


# static fields
.field public static final b:LTh1;


# instance fields
.field public a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LTh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LMN1;->b:LTh1;

    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/Object;
    .locals 1

    sget-object v0, LMN1;->b:LTh1;

    return-object v0
.end method
